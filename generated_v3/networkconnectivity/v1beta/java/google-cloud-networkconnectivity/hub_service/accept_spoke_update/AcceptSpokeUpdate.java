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

package com.google.cloud.networkconnectivity.v1beta;

// [START networkconnectivity_v1beta_hubservice_accept_spoke_update]
import com.google.cloud.networkconnectivity.v1beta.AcceptSpokeUpdateRequest;
import com.google.cloud.networkconnectivity.v1beta.AcceptSpokeUpdateResponse;
import com.google.cloud.networkconnectivity.v1beta.HubName;
import com.google.cloud.networkconnectivity.v1beta.HubServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AcceptSpokeUpdate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String hubId = "example-hub-id";
    String spokeEtag = "example-spoke-etag";
    String spokeUri = "example-spoke-uri";
    acceptSpokeUpdate(projectId, hubId, spokeEtag, spokeUri);
  }

  public static void acceptSpokeUpdate(
      String projectId, String hubId, String spokeEtag, String spokeUri) throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      String name = HubName.of(projectId, hubId).toString();
      AcceptSpokeUpdateRequest request =
          AcceptSpokeUpdateRequest.newBuilder()
              .setName(name)
              .setSpokeUri(spokeUri)
              .setSpokeEtag(spokeEtag)
              .build();

      AcceptSpokeUpdateResponse response =
          client.acceptSpokeUpdateAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Spoke update accepted: " + response.getSpoke().getName());
    }
  }
}
// [END networkconnectivity_v1beta_hubservice_accept_spoke_update]