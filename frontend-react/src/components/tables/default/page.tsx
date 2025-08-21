"use client";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";
import { FaChevronLeft, FaChevronRight } from "react-icons/fa";
import ReactPaginate from "react-paginate";

// ||||||||||||||||||||||||||||| TableDefaultComponent Component ||||||||||||||||||||||||||||||||||||

interface ITableDefaultComponentProps {
  children: React.ReactNode;
  pageCount: number;
  handlePageChange: (event: { selected: number }) => void;
}

const TableDefaultComponent: FC<ITableDefaultComponentProps> = ({
  children,
  pageCount,
  handlePageChange,
}) => {
  // ||||||| Return |||||||
  return (
    <section className="flex flex-col gap-4">
      <div className="overflow-x-auto">
        {children}
        <ReactPaginate
          breakLabel="..."
          nextLabel={
            <FaChevronRight className="cursor-pointer h-6 w-6 p-1 rounded-full bg-tw-secondary text-tw-text-light" />
          }
          previousLabel={
            <FaChevronLeft className="cursor-pointer h-6 w-6 p-1 rounded-full bg-tw-secondary text-tw-text-light" />
          }
          onPageChange={(event) => handlePageChange(event)}
          marginPagesDisplayed={1}
          pageRangeDisplayed={3}
          pageCount={pageCount}
          containerClassName="pagniation-ref"
          pageClassName="pagniation-ref-tab"
          activeClassName="pagniation-ref-tab-active"
        />
      </div>
    </section>
  );
};
export default TableDefaultComponent;
