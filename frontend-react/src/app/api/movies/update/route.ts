// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const PUT = async (req: NextRequest) => {
  try {
    const id = req.nextUrl.searchParams.get("id");
    const route = apiRoutes.movies.base + "/" + id;
    const body = await req.json();
    const data = (await customAxios.put(route, body)).data;
    return NextResponse.json(data);
  } catch (e) {
    console.log("An error occured: ", e);
    return NextResponse.error();
  }
};
