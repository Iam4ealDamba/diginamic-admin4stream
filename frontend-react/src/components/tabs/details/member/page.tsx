"use client";

import RatingComponent from "@/components/rating/page";
import { MediaOneModel } from "@/models/media/media.model";
import { MemberOneModel } from "@/models/entities/member/member.model";

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||

import { FC } from "react";

// ||||||||||||||||||||||||||||| MemberTabsDetailsComponent Component ||||||||||||||||||||||||||||||||||||

interface IMemberTabsDetailsComponentProps {
  data: MemberOneModel;
}

const MemberTabsDetailsComponent: FC<IMemberTabsDetailsComponentProps> = ({
  data,
}) => {
  // Return
  return (
    <section
      aria-label="content"
      className="flex items-start gap-x-6 bg-white py-4 px-6 rounded-lg"
    >
      <div aria-label="content-right" className="space-y-3">
        <div aria-label="username" className="content-right-grid">
          <h4 className="font-semibold">Username:</h4>
          <p>{data.username}</p>
        </div>
        <div aria-label="firstname" className="content-right-grid">
          <h4 className="font-semibold">Prénom:</h4>
          <p>{data.firstName}</p>
        </div>
        <div aria-label="lastname" className="content-right-grid">
          <h4 className="font-semibold">Nom de famille:</h4>
          <p>{data.lastName}</p>
        </div>
        <div aria-label="email" className="content-right-grid">
          <h4 className="font-semibold">Adresse email:</h4>
          <p>{data.email}</p>
        </div>
        <div aria-label="role" className="content-right-grid">
          <h4 className="font-semibold">Role:</h4>
          <p>{data.role}</p>
        </div>
      </div>
    </section>
  );
};
export default MemberTabsDetailsComponent;
