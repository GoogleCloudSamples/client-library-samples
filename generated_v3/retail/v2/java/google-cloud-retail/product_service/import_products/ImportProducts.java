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

package com.google.cloud.retail.v2;

// [START retail_v2_productservice_import_products]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ImportProducts {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    String branchId = "default_branch";
    importProducts(projectId, locationId, catalogId, branchId);
  }

  public static void importProducts(
      String projectId, String locationId, String catalogId, String branchId) {
    try (ProductServiceClient client = ProductServiceClient.create()) {
      String parent = BranchName.of(projectId, locationId, catalogId, branchId).toString();

      Product product =
          Product.newBuilder()
              .setId("example-product-id")
              .setTitle("Example Product Title")
              .build();

      ProductInlineSource inlineSource =
          ProductInlineSource.newBuilder().addProducts(product).build();

      ProductInputConfig inputConfig =
          ProductInputConfig.newBuilder().setProductInlineSource(inlineSource).build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("title").build();

      ImportProductsRequest request =
          ImportProductsRequest.newBuilder()
              .setParent(parent)
              .setInputConfig(inputConfig)
              .setUpdateMask(updateMask)
              .build();

      ImportProductsResponse response = client.importProductsAsync(request).get();
      System.out.println(
          "ImportProducts completed successfully. Errors count: "
              + response.getErrorSamplesCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: ImportProducts operation failed for branch "
              + branchId
              + " in catalog "
              + catalogId
              + " (project "
              + projectId
              + ", location "
              + locationId
              + "): "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: ImportProducts execution failed for branch "
              + branchId
              + " in catalog "
              + catalogId
              + " (project "
              + projectId
              + ", location "
              + locationId
              + "): "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: ImportProducts operation interrupted for branch "
              + branchId
              + " in catalog "
              + catalogId
              + " (project "
              + projectId
              + ", location "
              + locationId
              + "): "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create ProductServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2_productservice_import_products]