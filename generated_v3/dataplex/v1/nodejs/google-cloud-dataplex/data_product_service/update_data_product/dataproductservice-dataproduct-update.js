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

// [START dataplex_v1_dataproductservice_dataproduct_update]
'use strict';

const {DataProductServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataProductServiceClient();

/**
 * Updates an existing Dataplex data product.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dataplex location ID (for example, "us-central1").
 * @param {string} dataProductId - The identifier of the existing Data Product to update (for example, "example-data-product").
 */
async function updateDataProduct(projectId, locationId, dataProductId) {
  try {
    const dataProduct = {
      name: `projects/${projectId}/locations/${locationId}/dataProducts/${dataProductId}`,
      description: 'Updated description for the data product',
    };
    const updateMask = {
      paths: ['description'],
    };

    // Initiate the long-running operation to update the data product
    const [operation] = await client.updateDataProduct({
      dataProduct,
      updateMask,
    });

    // Wait for the operation to complete
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.description !== undefined) {
      console.log(`Description: ${response.description}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Data product not found (projectId=${projectId}, locationId=${locationId}, dataProductId=${dataProductId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, dataProductId=${dataProductId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (projectId=${projectId}, locationId=${locationId}, dataProductId=${dataProductId}): ${err.message}`);
    } else {
      console.error(`error: Failed to update data product (projectId=${projectId}, locationId=${locationId}, dataProductId=${dataProductId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateDataProduct };
// [END dataplex_v1_dataproductservice_dataproduct_update]