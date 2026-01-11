import { Link } from "react-router-dom";
import products from "../../data/products.json";

interface Props {
  id: number;
  price?: number;
  title?: string;
  type?: string;
}

export default function Card({ id, price, title, type }: Props) {
  const product = products.find((p) => p.id === id);

  if (!product) {
    return <div>Товар не найден</div>;
  }

  const image = product.images[0];
  const displayPrice = price ?? product.price;
  const dividedPrice = String(displayPrice).replace(/(\d)(?=(\d{3})+(?!\d))/g, "$1 ");

  return (
    <Link
      to={`/catalog/${id}`}
      className={type === "sale-card" ? "top-sales-card" : "card"}
    >
      <img src={image} className="card-image" alt={product.title} />
      <div className="card-info">
        <div className="hit-card-title">{product.title}</div>
        <div className="hit-card-price">{dividedPrice} руб.</div>
        <div className="order-btn btn-template">Заказать</div>
      </div>
    </Link>
  );
}
