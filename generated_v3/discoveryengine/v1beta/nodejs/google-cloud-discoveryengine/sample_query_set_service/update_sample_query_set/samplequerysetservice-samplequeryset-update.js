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

// [START discoveryengine_v1beta_samplequerysetservice_samplequeryset_update]
'use strict';

const {SampleQuerySetServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new SampleQuerySetServiceClient();

/**
 * Updates a sample query set in Discovery Engine.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID (for example, 'global').
 * @param {string} sampleQuerySetId - The ID of the SampleQuerySet to update.
 */
async function updateSampleQuerySet(projectId, locationId, sampleQuerySetId) {
  try {
    const sampleQuerySet = {
      name: `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}`,
      displayName: 'Updated Query Set',
    };

    const updateMask = {
      paths: ['display_name'],
    };

    const request = {
      sampleQuerySet,
      updateMask,
    };

    const [response] = await client.updateSampleQuerySet(request);

    console.log(`Updated sample query set: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Sample query set not found: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API operation failed: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateSampleQuerySet };
// [END discoveryengine_v1beta_samplequerysetservice_samplequeryset_update]