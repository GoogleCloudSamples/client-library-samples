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

// [START vision_v1_productsearch_referenceimages_list]

const {ProductSearchClient} = require('@google-cloud/vision');
const {status} = require('@grpc/grpc-js');

const client = new ProductSearchClient();

/**
 * Lists reference images for a product.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} productId - The ID of the parent Product. Sourced from a previously created Product or caller-assigned identifier.
 */
async function listReferenceImages(projectId, locationId, productId) {
  try {
    const parent = client.productPath(projectId, locationId, productId);
    const request = {
      parent,
    };

    const [referenceImages] = await client.listReferenceImages(request);
    console.log(`Listed reference images for product: ${productId}`);
    if (referenceImages.length === 0) {
      console.log('No reference images found.');
    }
    for (const image of referenceImages) {
      console.log(`Reference image name: ${image.name}`);
      console.log(`Reference image URI: ${image.uri}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListReferenceImages request failed for product ${productId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END vision_v1_productsearch_referenceimages_list]

module.exports = { listReferenceImages };