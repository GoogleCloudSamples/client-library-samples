/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START dataplex_v1_dataproductservice_dataproduct_create]

const {DataProductServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataProductServiceClient();

/**
 * Use the createDataProduct method
 *
 * @param {string} locationId - The Google Cloud region where the data product is located (for example, 'us-central1').
 * @param {string} dataProductId - The ID of the data product to create. Must start with a lowercase letter, followed by up to 62 lowercase letters, numbers, or hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function createDataProduct(locationId, dataProductId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const dataProduct = {
      displayName: 'Example Data Product',
      ownerEmails: ['example-owner@example.com'],
    };

    const [operation] = await client.createDataProduct({
      parent,
      dataProductId,
      dataProduct,
    });
    const [response] = await operation.promise();
    console.log(`Created data product: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a unique data product ID and retry the request: ${err.message}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent project and location exist and the identifiers are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreateDataProduct request failed for data product ${dataProductId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END dataplex_v1_dataproductservice_dataproduct_create]

module.exports = { createDataProduct };