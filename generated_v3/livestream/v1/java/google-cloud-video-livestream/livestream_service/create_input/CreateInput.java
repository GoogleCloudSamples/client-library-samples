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

package com.google.cloud.livestream.v1;

// [START livestream_v1_livestreamservice_input_create]
import com.google.cloud.video.livestream.v1.Input;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateInput {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String inputId = "example-input-id";
    createInput(projectId, locationId, inputId);
  }

  public static void createInput(String projectId, String locationId, String inputId)
      throws IOException, ExecutionException, InterruptedException {
    try (LivestreamServiceClient client = LivestreamServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Input input = Input.newBuilder().setType(Input.Type.RTMP_PUSH).build();
      Input response = client.createInputAsync(parent, input, inputId).get();
      System.out.println("Created input: " + response.getName());
    }
  }
}
// [END livestream_v1_livestreamservice_input_create]