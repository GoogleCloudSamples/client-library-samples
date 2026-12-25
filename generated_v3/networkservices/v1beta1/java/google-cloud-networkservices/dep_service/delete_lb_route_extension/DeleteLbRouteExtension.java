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

package com.google.cloud.networkservices.v1beta1;

// [START networkservices_v1beta1_depservice_lbrouteextension_delete]
import com.google.cloud.networkservices.v1beta1.DepServiceClient;
import com.google.cloud.networkservices.v1beta1.LbRouteExtensionName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteLbRouteExtension {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String lbRouteExtensionId = "example-lb-route-extension-id";
    deleteLbRouteExtension(projectId, locationId, lbRouteExtensionId);
  }

  public static void deleteLbRouteExtension(
      String projectId, String locationId, String lbRouteExtensionId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (DepServiceClient client = DepServiceClient.create()) {
      String name = LbRouteExtensionName.of(projectId, locationId, lbRouteExtensionId).toString();
      client.deleteLbRouteExtensionAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted LbRouteExtension: " + name);
    }
  }
}
// [END networkservices_v1beta1_depservice_lbrouteextension_delete]