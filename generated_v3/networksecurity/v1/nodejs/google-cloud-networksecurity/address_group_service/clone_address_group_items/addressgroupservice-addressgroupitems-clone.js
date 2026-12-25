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

// [START networksecurity_v1_addressgroupservice_clone_address_group_items]

const {AddressGroupServiceClient} = require('@google-cloud/network-security').v1;
const {status} = require('@grpc/grpc-js');

const client = new AddressGroupServiceClient();

/**
 * Clones items from a source address group into a destination address group.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the address groups reside.
 * @param {string} destinationAddressGroupId - The ID of the destination address group.
 * @param {string} sourceAddressGroupId - The ID of the source address group.
 */
async function cloneAddressGroupItems(projectId, locationId, destinationAddressGroupId, sourceAddressGroupId) {
  try {
    const addressGroup = `projects/${projectId}/locations/${locationId}/addressGroups/${destinationAddressGroupId}`;
    const sourceAddressGroup = `projects/${projectId}/locations/${locationId}/addressGroups/${sourceAddressGroupId}`;

    const request = {
      addressGroup,
      sourceAddressGroup,
    };

    // Initiate the long-running operation to clone items
    const [operation] = await client.cloneAddressGroupItems(request);
    const [response] = await operation.promise();

    console.log(`Cloned address group items: ${response.name || addressGroup}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the resources exist and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CloneAddressGroupItems request failed for destination address group ${destinationAddressGroupId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END networksecurity_v1_addressgroupservice_clone_address_group_items]

module.exports = { cloneAddressGroupItems };