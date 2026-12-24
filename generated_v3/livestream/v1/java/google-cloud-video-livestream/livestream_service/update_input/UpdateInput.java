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

package com.google.cloud.video.livestream.v1;

// [START livestream_v1_livestreamservice_input_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateInput {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String inputId = "example-input-id";
    updateInput(projectId, locationId, inputId);
  }

  public static void updateInput(String projectId, String locationId, String inputId)
      throws Exception {
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      Input input =
          Input.newBuilder()
              .setName(InputName.of(projectId, locationId, inputId).toString())
              .setTier(Input.Tier.SD)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("tier").build();

      // UpdateInput is a long-running operation; wait for it to complete.
      Input response = client.updateInputAsync(input, updateMask).get();
      System.out.println("Updated input: " + response.getName());
    } catch (ApiException | ExecutionException e) {
      System.err.println(
          "Error: UpdateInput operation failed for input "
              + inputId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END livestream_v1_livestreamservice_input_update]