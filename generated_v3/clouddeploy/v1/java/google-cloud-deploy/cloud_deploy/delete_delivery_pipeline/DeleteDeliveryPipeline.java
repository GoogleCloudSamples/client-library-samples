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

package com.google.cloud.deploy.v1;

// [START clouddeploy_v1_clouddeploy_deliverypipeline_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.DeliveryPipelineName;
import com.google.cloud.deploy.v1.OperationMetadata;
import com.google.protobuf.Empty;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteDeliveryPipeline {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    String locationId = "example-location_id";
    deleteDeliveryPipeline(projectId, deliveryPipelineId, locationId);
  }

  public static void deleteDeliveryPipeline(
      String projectId, String deliveryPipelineId, String locationId) throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String name = DeliveryPipelineName.of(projectId, locationId, deliveryPipelineId).toString();

      OperationFuture<Empty, OperationMetadata> future = client.deleteDeliveryPipelineAsync(name);

      // Wait for the long-running operation to complete.
      future.get(5, TimeUnit.MINUTES);
      System.out.println("Deleted delivery pipeline: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the delivery pipeline exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteDeliveryPipeline request failed for delivery pipeline "
              + deliveryPipelineId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          "Error: DeleteDeliveryPipeline operation timed out or was interrupted for delivery pipeline "
              + deliveryPipelineId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteDeliveryPipeline operation failed to execute for delivery pipeline "
              + deliveryPipelineId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CloudDeployClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_deliverypipeline_delete]