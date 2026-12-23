// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.datastream.v1;

// [START datastream_v1_datastream_streams_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.datastream.v1.DatastreamClient;
import com.google.cloud.datastream.v1.LocationName;
import com.google.cloud.datastream.v1.Stream;
import java.io.IOException;

public class ListStreams {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listStreams(projectId, locationId);
  }

  public static void listStreams(String projectId, String locationId) throws Exception {
    try (DatastreamClient client = DatastreamClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (Stream stream : client.listStreams(parent).iterateAll()) {
        System.out.println("Stream name: " + stream.getName());
        System.out.println("Stream state: " + stream.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListStreams request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END datastream_v1_datastream_streams_list]