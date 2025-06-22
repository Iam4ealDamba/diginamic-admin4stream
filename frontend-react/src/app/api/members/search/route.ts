// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const { name } = await req.json();
    const route = apiRoutes.members.search;
    const data = (await customAxios.post(route, { name })).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};
