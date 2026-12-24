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

// [START networkservices_v1beta1_depservice_extensionbindings_list]

const {DepServiceClient} = require('@google-cloud/networkservices').v1beta1;
const {status} = require('@grpc/grpc-js');

const client = new DepServiceClient();

/**
 * Lists extension bindings in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the extension bindings are located (for example, 'global' or 'us-central1').
 */
async function listExtensionBindings(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [extensionBindings] = await client.listExtensionBindings(request);
    if (!extensionBindings || extensionBindings.length === 0) {
      console.log('No extension bindings found.');
      return;
    }

    for (const extensionBinding of extensionBindings) {
      console.log(`Extension binding: ${extensionBinding.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListExtensionBindings request failed for project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END networkservices_v1beta1_depservice_extensionbindings_list]

module.exports = { listExtensionBindings };