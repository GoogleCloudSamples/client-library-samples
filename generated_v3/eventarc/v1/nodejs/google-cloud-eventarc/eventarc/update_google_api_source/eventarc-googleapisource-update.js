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

// [START eventarc_v1_eventarc_googleapisource_update]
'use strict';

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Updates the display name of an existing Eventarc Google API source.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Google API Source is located (for example, 'us-central1').
 * @param {string} googleApiSourceId - The user-provided identifier of the existing Google API Source to update. Format: ^[a-z]([a-z0-9-]{0,61}[a-z0-9])?$.
 */
async function updateGoogleApiSource(projectId, locationId, googleApiSourceId) {
  try {
    const googleApiSource = {
      name: `projects/${projectId}/locations/${locationId}/googleApiSources/${googleApiSourceId}`,
      displayName: 'Updated Google API Source',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    // UpdateGoogleApiSource returns a long-running operation
    const [operation] = await client.updateGoogleApiSource({
      googleApiSource,
      updateMask,
    });

    const [response] = await operation.promise();
    console.log(`Updated Google API Source: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
  } catch (err) {
    const context = `project_id=${projectId} location=${locationId} google_api_source_id=${googleApiSourceId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Google API Source not found (${context}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (${context}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (${context}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with code ${err.code} (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateGoogleApiSource };
// [END eventarc_v1_eventarc_googleapisource_update]