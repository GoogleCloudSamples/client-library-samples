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

package com.google.cloud.datastream.v1alpha1;

// [START datastream_v1alpha1_datastream_stream_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.datastream.v1alpha1.DatastreamClient;
import com.google.cloud.datastream.v1alpha1.Stream;

public class GetStream {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String streamId = "example-stream_id";
    getStream(projectId, locationId, streamId);
  }

  public static void getStream(String projectId, String locationId, String streamId)
      throws Exception {
    try (DatastreamClient client = DatastreamClient.create()) {
      // Format the stream resource name from the project, location, and stream identifiers.
      String name =
          String.format("projects/%s/locations/%s/streams/%s", projectId, locationId, streamId);

      Stream stream = client.getStream(name);

      System.out.println("Stream name: " + stream.getName());
      System.out.println("Stream state: " + stream.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: getStream request failed for stream "
              + streamId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END datastream_v1alpha1_datastream_stream_get]