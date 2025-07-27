"use client";

import RegularModalComponent from "@/components/modals/regular-modal/page";
import TableDefaultComponent from "@/components/tables/default/page";
import { MeiliResponseMembersModel } from "@/models/meili/meili.model";
import { MemberOneModel } from "@/models/entities/member/member.model";
import ResponseModel from "@/models/response/response.model";
import WrapperComponent from "@/wrapper/wrapper";
import axios from "axios";
import Link from "next/link";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC, useEffect, useRef, useState } from "react";
import { FaFilm, FaTrash, FaUsers } from "react-icons/fa";
import { HiOutlinePlusCircle } from "react-icons/hi";
import TableLoaderComponent from "@/components/loader/table-loader/page";
import { useAppSelector } from "@/store/store";
import { customAxiosClient } from "@/services/axios.service";
import { getCookie } from "cookies-next";

// ||||||||||||||||||||||||||||| MembersPage Component ||||||||||||||||||||||||||||||||||||

interface IMembersPageProps {}

const MembersPage: FC<IMembersPageProps> = ({}) => {
  // Variables
  const title = "Tout les membres";

  // ||||||| Reducer |||||||
  const currentSlice = useAppSelector((state) => state.current);

  // ||||||| States |||||||
  const [members, setMembers] = useState<MemberOneModel[]>();
  const [selectedMembers, setSelectedMembers] = useState<number[]>([]);
  const [query, setQuery] = useState<string>("");
  const [roleToFilter, setRoleToFilter] = useState<string>("");
  const [limit, setLimit] = useState<number>(10);
  const [currentPage, setCurrentPage] = useState<number>(1);
  const [pageCount, setPageCount] = useState<number>(0);
  const [isFetching, setIsFetching] = useState<boolean>(true);
  const [showModal, setShowModal] = useState<boolean>(false);
  const [isCurrentUser, setIsCurrentUserSelectable] = useState<boolean>(false);

  const selectAllRef = useRef<HTMLInputElement>(null);

  // ||||||| Functions |||||||
  const fetchMembers = async () => {
    let results = await customAxiosClient
      .post(
        "/api/members/search",
        {
          query: query,
          roleToFilter: roleToFilter,
          limit: limit,
          offset: (currentPage - 1) * limit,
        },
        {
          headers: { Authorization: `Bearer ${getCookie("JTS")}` },
        }
      )
      .then((res) => res.data as ResponseModel<MeiliResponseMembersModel<any>>);

    if (results.code === 200) {
      setMembers(results.data.hits);
      setPageCount(Math.ceil(results.data.total / limit));
    } else {
      setMembers([]);
      setPageCount(0);
    }

    setIsFetching(false);
  };
  const deleteMembers = async () => {
    if (selectedMembers.length > 0) {
      for (let item in selectedMembers) {
        await customAxiosClient
          .delete(`/api/members/delete?id=${selectedMembers[item]}`, {
            headers: { Authorization: `Bearer ${getCookie("JTS")}` },
          })
          .then((res) => res.data);
      }
      setSelectedMembers([]);
      location.reload();
    }
  };
  const selectAll = (e: any) => {
    if (e.target.checked) {
      let memberList: number[] = [];

      // reset selected members
      setSelectedMembers([]);

      // add all members
      members?.forEach((member) => {
        if (currentSlice.user.id !== undefined) {
          if (member.id !== currentSlice.user.id) {
            memberList.push(member.id);
          }
        } else {
          memberList.push(member.id);
        }
      });

      // push all members to selected
      setSelectedMembers(memberList);
    } else {
      setSelectedMembers([]);
    }

    // if (currentSlice.user.id !== undefined) {
    //   if (selectedMembers.length === (members?.length ?? 0) - 1) {
    //     setSelectedMembers([]);
    //   } else {
    //     let memberList: number[] = [];
    //     members?.forEach((member) => {
    //       if (currentSlice.user.id !== undefined) {
    //         if (member.id !== currentSlice.user.id) {
    //           memberList.push(member.id);
    //         }
    //       } else {
    //         memberList.push(member.id);
    //       }
    //     });

    //     setSelectedMembers(memberList);
    //   }
    // } else {
    // }
  };
  const handlePageChange = (event: { selected: number }) => {
    setCurrentPage(event.selected + 1);
    setIsFetching(true);
    setSelectedMembers([]);

    if (selectAllRef.current) {
      selectAllRef.current.checked = false;
    }
  };

  const handleIsMemberSelectable = (memberId: number) => {
    if (currentSlice.user.id && currentSlice.user.id === memberId) {
      return true;
    } else {
      return false;
    }
  };

  // ||||||| UseEffects |||||||
  useEffect(() => {
    fetchMembers();
  }, [isFetching]);

  useEffect(() => {
    console.log(selectedMembers);
  }, [selectedMembers.length]);

  // Return
  return (
    <WrapperComponent>
      <section aria-label="members-page" className="flex flex-col gap-y-8">
        <section
          aria-label="title"
          className="flex items-center justify-between"
        >
          <div
            aria-label="left"
            className="flex items-center justify-between gap-x-2"
          >
            <div
              aria-label="text"
              className="flex items-center justify-between gap-x-2"
            >
              <div
                aria-label="icon"
                className="flex items-center justify-center h-10 w-10 rounded-full bg-tw-secondary text-tw-text-light"
              >
                <FaUsers className="text-2xl" />
              </div>
              <h1>{title}</h1>
            </div>
          </div>
          <div aria-label="right" className="space-x-4">
            <button
              className="btn text-tw-text-light bg-tw-error"
              hidden={!selectedMembers.length}
              onClick={() => setShowModal(true)}
            >
              <FaTrash className="text-2xl" />
              Tout supprimer
            </button>
            <Link className="btn text-tw-text-light" href="/members/add">
              <HiOutlinePlusCircle className="text-2xl" />
              Ajouter un membre
            </Link>
          </div>
        </section>
        <TableDefaultComponent
          pageCount={pageCount}
          handlePageChange={handlePageChange}
        >
          {isFetching ? (
            <TableLoaderComponent></TableLoaderComponent>
          ) : (
            <table className="table table-sm">
              <thead>
                <tr>
                  <th>
                    <input
                      type="checkbox"
                      id=""
                      onClick={(e) => selectAll(e)}
                      ref={selectAllRef}
                    />
                  </th>
                  <th>Id</th>
                  <th>Username</th>
                  <th>Prénom</th>
                  <th>Nom</th>
                  <th>Email</th>
                  <th>Rôle</th>
                </tr>
              </thead>
              <tbody>
                {members?.map((member) => (
                  <tr key={member.id}>
                    <td>
                      <input
                        type="checkbox"
                        hidden={handleIsMemberSelectable(member.id)}
                        value={member.id}
                        checked={selectedMembers.includes(member.id)}
                        onChange={(e) => {
                          if (e.target.checked) {
                            setSelectedMembers((prev) => [...prev, member.id]);
                          } else {
                            setSelectedMembers((prev) =>
                              prev.filter((id) => id !== member.id)
                            );
                          }
                        }}
                      />
                    </td>
                    <td>{member.id}</td>
                    <td>
                      <Link
                        href={`/members/${member.id}`}
                        className="max-w-[300px] truncate cursor-pointer font-semibold underline hover:text-tw-primary"
                        title={member.username}
                      >
                        {member.username}
                      </Link>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">
                        {member.firstName}
                      </p>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">
                        {member.lastName}
                      </p>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">{member.email}</p>
                    </td>
                    <td>
                      <p className="max-w-[300px] truncate">{member.role}</p>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </TableDefaultComponent>
      </section>
      <RegularModalComponent showModal={showModal}>
        <section className="h-full flex flex-col gap-y-4">
          <div
            aria-label="modal-title"
            className="flex items-center justify-between pb-2 border-b-2 border-b-black/20"
          >
            <h3 className="text-xl font-semibold">Supprimer membres</h3>
            <FaTrash className="text-2xl" />
          </div>
          <div aria-label="modal-content" className="flex-1 flex flex-col">
            <p className="flex-1 text-sm">
              Êtes-vous sûr de vouloir supprimer ces membres ?
            </p>
            <div
              aria-label="actions"
              className="flex items-center justify-end gap-x-4"
            >
              <button
                aria-label="cancel"
                className="btn btn-secondary"
                onClick={() => setShowModal(false)}
              >
                Annuler
              </button>
              <button
                aria-label="confirm"
                className="btn bg-tw-error text-tw-text-light"
                onClick={() => deleteMembers()}
              >
                Supprimer
              </button>
            </div>
          </div>
        </section>
      </RegularModalComponent>
    </WrapperComponent>
  );
};
export default MembersPage;
