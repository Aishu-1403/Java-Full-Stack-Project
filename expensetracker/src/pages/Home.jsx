import { useEffect, useState } from "react";
import { getExpenses, addExpense, deleteExpense } from "../api/expenseApi";

function Home() {
  const [expenses, setExpenses] = useState([]);

  const [form, setForm] = useState({
    title: "",
    amount: "",
    category: "",
    date: "",
  });

  // ✅ FIX: function declared BEFORE useEffect
  const loadExpenses = async () => {
    const res = await getExpenses();
    setExpenses(res.data);
  };

  useEffect(() => {
    const fetchData = async () => {
      const res = await getExpenses();
      setExpenses(res.data);
    };

    fetchData();
  }, []);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    await addExpense(form);
    setForm({ title: "", amount: "", category: "", date: "" });
    loadExpenses();
  };

  const handleDelete = async (id) => {
    await deleteExpense(id);
    loadExpenses();
  };

  const total = expenses.reduce((sum, e) => sum + Number(e.amount || 0), 0);

  return (
    <div className="min-h-screen bg-gray-100 p-6">
      {/* HEADER */}
      <h1 className="text-3xl font-bold text-center text-gray-800 mb-2">
        💰 Expense Tracker
      </h1>

      <h2 className="text-center text-green-600 font-semibold text-xl mb-6">
        Total Expense: ₹{total}
      </h2>

      {/* FORM */}
      <form
        onSubmit={handleSubmit}
        className="bg-white p-4 rounded-lg shadow-md flex flex-wrap gap-3 justify-center mb-6"
      >
        <input
          name="title"
          placeholder="Title"
          value={form.title}
          onChange={handleChange}
          className="border p-2 rounded w-40"
        />

        <input
          name="amount"
          placeholder="Amount"
          value={form.amount}
          onChange={handleChange}
          className="border p-2 rounded w-32"
        />

        <input
          name="category"
          placeholder="Category"
          value={form.category}
          onChange={handleChange}
          className="border p-2 rounded w-40"
        />

        <input
          type="date"
          name="date"
          value={form.date}
          onChange={handleChange}
          className="border p-2 rounded"
        />

        <button
          type="submit"
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          + Add
        </button>
      </form>

      {/* LIST */}
      <div className="max-w-3xl mx-auto space-y-3">
        {expenses.map((e) => (
          <div
            key={e.id}
            className="bg-white p-4 rounded-lg shadow flex justify-between items-center hover:shadow-lg transition"
          >
            {/* LEFT */}
            <div>
              <h3 className="font-semibold text-lg text-gray-800">{e.title}</h3>
              <p className="text-sm text-gray-500">
                {e.category} • {e.date}
              </p>
            </div>

            {/* RIGHT */}
            <div className="text-right">
              <p className="text-red-500 font-bold text-lg">₹{e.amount}</p>

              <button
                onClick={() => handleDelete(e.id)}
                className="text-sm bg-red-500 text-white px-3 py-1 rounded mt-1 hover:bg-red-600"
              >
                Delete
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

export default Home;
