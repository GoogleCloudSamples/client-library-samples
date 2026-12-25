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

// [START gkehub_v1_gkehub_feature_create]
'use strict';

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Creates a GKE Hub feature in the specified fleet.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud location ID ('global').
 * @param {string} featureId - Identifier of the feature to create.
 */
async function createFeature(projectId, locationId, featureId) {
  try {
    // Feature resources represent fleet-level capabilities.
    const feature = {
      labels: {
        'example-key': 'example-value',
      },
    };

    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
      featureId,
      feature,
    };

    // CreateFeature initiates a long-running operation.
    const [operation] = await client.createFeature(request);
    const [response] = await operation.promise();

    console.log(`Feature created: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.log(`Feature ${featureId} already exists: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Failed precondition: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code) {
      console.error(`GKE Hub API error (${err.code}): ${err.message}`);
    } else {
      console.error(`Unexpected error: ${err.message}`);
    }
  }
}

module.exports = {createFeature};
// [END gkehub_v1_gkehub_feature_create]