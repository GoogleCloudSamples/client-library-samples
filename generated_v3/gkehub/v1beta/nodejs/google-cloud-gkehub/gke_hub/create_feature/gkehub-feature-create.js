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

// [START gkehub_v1beta_gkehub_feature_create]
'use strict';

const {GkeHubClient} = require('@google-cloud/gke-hub');
const {status} = require('@grpc/grpc-js');

const client = new GkeHubClient();

/**
 * Creates a GKE Hub feature and waits for the operation to complete.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the Feature. GKE Hub features are supported in the 'global' location.
 * @param {string} featureId - The ID of the feature to create (for example, 'configmanagement').
 */
async function createFeature(projectId, locationId, featureId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const resource = {
      labels: {
        environment: 'example-environment',
      },
    };

    const request = {
      parent,
      featureId,
      resource,
    };

    const [operation] = await client.createFeature(request);
    const [response] = await operation.promise();

    console.log(`Created feature: ${response.name}`);
  } catch (err) {
    if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: failed precondition creating feature ${featureId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: feature ${featureId} already exists in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied creating feature ${featureId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument creating feature ${featureId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error (${err.code}) creating feature ${featureId} in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: unexpected error creating feature ${featureId} in projects/${projectId}/locations/${locationId}:`, err);
    }
    throw err;
  }
}

module.exports = {createFeature};
// [END gkehub_v1beta_gkehub_feature_create]