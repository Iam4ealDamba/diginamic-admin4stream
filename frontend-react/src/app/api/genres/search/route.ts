import { customAxios } from "@/services/axios.service";
// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const { name } = await req.json();
    const route = apiRoutes.genres.search;
    const data = (await customAxios.post(route, { name })).data;
    return NextResponse.json(data);
  } catch (e) {
    console.log("An error occured: ", e);
    return NextResponse.error();
  }
};
