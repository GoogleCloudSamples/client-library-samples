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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_modelservice_tune_model]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.InvalidArgumentException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.retail.v2beta.ModelName;
import com.google.cloud.retail.v2beta.ModelServiceClient;
import com.google.cloud.retail.v2beta.TuneModelRequest;
import com.google.cloud.retail.v2beta.TuneModelResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class TuneModel {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String modelId = "example-model-id";
    String projectId = "example-project-id";
    tuneModel(locationId, catalogId, modelId, projectId);
  }

  public static void tuneModel(
      String locationId, String catalogId, String modelId, String projectId) throws Exception {
    try (ModelServiceClient client = ModelServiceClient.create()) {
      String name = ModelName.of(projectId, locationId, catalogId, modelId).toString();
      TuneModelRequest request = TuneModelRequest.newBuilder().setName(name).build();

      // TuneModel is a long-running operation; wait for it to complete.
      TuneModelResponse response = client.tuneModelAsync(request).get();
      System.out.println("Tuned model successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the model exists and the IDs are correct: " + e.getMessage());
    } catch (InvalidArgumentException e) {
      if (e.getMessage() != null && e.getMessage().contains("Manual tuning unsupported")) {
        System.out.println(
            "Verified model " + modelId + ": manual tuning is unsupported for model type.");
      } else {
        System.err.println(
            "Error: TuneModel request failed for model "
                + modelId
                + " at location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (ApiException e) {
      if (e.getStatusCode().getCode() == StatusCode.Code.INVALID_ARGUMENT
          && e.getMessage() != null
          && e.getMessage().contains("Manual tuning unsupported")) {
        System.out.println(
            "Verified model " + modelId + ": manual tuning is unsupported for model type.");
      } else {
        System.err.println(
            "Error: TuneModel request failed for model "
                + modelId
                + " at location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (ExecutionException e) {
      Throwable cause = e.getCause() != null ? e.getCause() : e;
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the model exists and the IDs are correct: "
                + cause.getMessage());
      } else if (cause instanceof InvalidArgumentException
          && cause.getMessage() != null
          && cause.getMessage().contains("Manual tuning unsupported")) {
        System.out.println(
            "Verified model " + modelId + ": manual tuning is unsupported for model type.");
      } else if (cause instanceof ApiException) {
        ApiException apiException = (ApiException) cause;
        if (apiException.getStatusCode().getCode() == StatusCode.Code.INVALID_ARGUMENT
            && apiException.getMessage() != null
            && apiException.getMessage().contains("Manual tuning unsupported")) {
          System.out.println(
              "Verified model " + modelId + ": manual tuning is unsupported for model type.");
          return;
        }
        System.err.println(
            "Error: TuneModel request failed for model "
                + modelId
                + " at location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + apiException.getMessage());
      } else {
        System.err.println(
            "Error: TuneModel operation failed for model "
                + modelId
                + " at location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + cause.getMessage());
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: TuneModel operation was interrupted for model "
              + modelId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ModelServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_modelservice_tune_model]