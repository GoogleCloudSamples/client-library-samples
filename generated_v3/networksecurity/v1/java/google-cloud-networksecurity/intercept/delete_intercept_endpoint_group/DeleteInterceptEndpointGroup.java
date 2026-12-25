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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_intercept_interceptendpointgroup_delete]
import com.google.cloud.networksecurity.v1.InterceptClient;
import com.google.cloud.networksecurity.v1.InterceptEndpointGroupName;
import com.google.cloud.networksecurity.v1.InterceptSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteInterceptEndpointGroup {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String interceptEndpointGroupId = "example-intercept-endpoint-group-id";
    if (args.length >= 3) {
      projectId = args[0];
      locationId = args[1];
      interceptEndpointGroupId = args[2];
    }
    deleteInterceptEndpointGroup(projectId, locationId, interceptEndpointGroupId);
  }

  public static void deleteInterceptEndpointGroup(
      String projectId, String locationId, String interceptEndpointGroupId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    InterceptSettings.Builder settingsBuilder = InterceptSettings.newBuilder();
    if (!"global".equals(locationId)) {
      settingsBuilder.setEndpoint(String.format("%s-networksecurity.googleapis.com:443", locationId));
    }

    try (InterceptClient client = InterceptClient.create(settingsBuilder.build())) {
      String name =
          InterceptEndpointGroupName.of(projectId, locationId, interceptEndpointGroupId).toString();

      // Delete the intercept endpoint group and wait for the long-running operation to complete.
      client.deleteInterceptEndpointGroupAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted Intercept Endpoint Group: %s%n", name);
    }
  }
}
// [END networksecurity_v1_intercept_interceptendpointgroup_delete]