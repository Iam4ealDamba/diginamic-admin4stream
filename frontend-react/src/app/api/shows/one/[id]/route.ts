// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const GET = async (
  req: NextRequest,
  {
    params,
  }: {
    params: {
      id: string;
    };
  }
) => {
  try {
    const id = params.id;
    console.log("id", id);
    const route = apiRoutes.shows.base + "/" + id;
    const data = (await customAxios.get(route)).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
