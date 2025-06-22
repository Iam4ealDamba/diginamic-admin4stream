"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { FaRegStar, FaStar } from "react-icons/fa";

// ||||||||||||||||||||||||||||| RatingComponent Component ||||||||||||||||||||||||||||||||||||

interface IRatingComponentProps {
  rating: number;
  size?: string;
}

const RatingComponent: FC<IRatingComponentProps> = ({
  rating,
  size = "text-sm",
}) => {
  // ||||||| Functions |||||||
  const getRating = () => {
    if (rating) {
      const rateBy5 = Math.floor(rating / 2);
      let starsNum = Array.from({ length: rateBy5 });
      let empty = Array.from({ length: 5 - rateBy5 });
      return {
        stars: starsNum,
        empty: empty,
      };
    } else {
      return {
        stars: [],
        empty: [],
      };
    }
  };

  // Return
  return (
    <div aria-label="icons" className="flex">
      {getRating().stars.map((_, index) => (
        <div
          key={index}
          aria-label="filled-stars"
          className={`${size} text-tw-secondary`}
        >
          <FaStar />
        </div>
      ))}
      {getRating().empty.map((_, index) => (
        <div
          key={index}
          aria-label="filled-stars"
          className={`${size} text-tw-secondary`}
        >
          <FaRegStar />
        </div>
      ))}
    </div>
  );
};
export default RatingComponent;
