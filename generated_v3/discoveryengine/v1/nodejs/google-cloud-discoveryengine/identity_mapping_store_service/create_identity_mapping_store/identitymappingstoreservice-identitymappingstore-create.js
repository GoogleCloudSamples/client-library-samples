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

// [START discoveryengine_v1_identitymappingstoreservice_identitymappingstore_create]

const {IdentityMappingStoreServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new IdentityMappingStoreServiceClient();

/**
 * Use the createIdentityMappingStore method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 * @param {string} identityMappingStoreId - The caller-chosen ID of the Identity Mapping Store to create. Must contain only letters, numbers, underscores, and hyphens with a maximum length of 63 characters.
 */
async function createIdentityMappingStore(projectId, locationId, identityMappingStoreId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const identityMappingStore = {};

    const request = {
      parent,
      identityMappingStore,
      identityMappingStoreId,
    };

    const [response] = await client.createIdentityMappingStore(request);
    console.log(`Created identity mapping store: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a unique identifier or delete the existing resource: ${err.message}`
      );
    } else {
      console.error(
        `Error: createIdentityMappingStore failed for identity mapping store ${identityMappingStoreId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END discoveryengine_v1_identitymappingstoreservice_identitymappingstore_create]

module.exports = { createIdentityMappingStore };