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

// [START clouddeploy_v1_clouddeploy_deliverypipeline_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.DeliveryPipeline;
import com.google.cloud.deploy.v1.DeliveryPipelineName;

public class GetDeliveryPipeline {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    getDeliveryPipeline(projectId, locationId, deliveryPipelineId);
  }

  public static void getDeliveryPipeline(
      String projectId, String locationId, String deliveryPipelineId) throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String name = DeliveryPipelineName.of(projectId, locationId, deliveryPipelineId).toString();

      DeliveryPipeline deliveryPipeline = client.getDeliveryPipeline(name);

      System.out.println("Pipeline name: " + deliveryPipeline.getName());
      System.out.println("Pipeline description: " + deliveryPipeline.getDescription());
      System.out.println("Pipeline create time: " + deliveryPipeline.getCreateTime().getSeconds());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: getDeliveryPipeline failed for delivery pipeline "
              + deliveryPipelineId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_deliverypipeline_get]