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

package com.google.cloud.run.v2;

// [START run_v2_services_service_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.run.v2.Container;
import com.google.cloud.run.v2.RevisionTemplate;
import com.google.cloud.run.v2.Service;
import com.google.cloud.run.v2.ServicesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateService {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String serviceId = "example-service";
    createService(projectId, locationId, serviceId);
  }

  public static void createService(String projectId, String locationId, String serviceId)
      throws Exception {
    try (ServicesClient client = ServicesClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      Container container =
          Container.newBuilder()
              .setImage("us-docker.pkg.dev/cloudrun/container/hello")
              .build();

      RevisionTemplate template =
          RevisionTemplate.newBuilder()
              .addContainers(container)
              .build();

      Service service =
          Service.newBuilder()
              .setDescription("Sample Cloud Run service")
              .setTemplate(template)
              .build();

      // Initiate the asynchronous creation operation and wait for completion.
      Service createdService =
          client.createServiceAsync(parent, service, serviceId).get(5, TimeUnit.MINUTES);

      System.out.println("Service created: " + createdService.getName());
      System.out.println("Service URI: " + createdService.getUri());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateService request failed for service "
              + serviceId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: CreateService operation execution failed for service "
              + serviceId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: CreateService operation interrupted for service "
              + serviceId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: CreateService operation timed out for service "
              + serviceId
              + " in location "
              + locationId
              + " of project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize ServicesClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END run_v2_services_service_create]