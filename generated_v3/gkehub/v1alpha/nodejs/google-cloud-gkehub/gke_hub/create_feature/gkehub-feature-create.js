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

// [START gkehub_v1alpha_gkehub_feature_create]
'use strict';

const {v1alpha} = require('@google-cloud/gke-hub');

const client = new v1alpha.GkeHubClient();

/**
 * Creates a GKE Hub feature.
 *
 * @param {string} projectId - Google Cloud project ID where the Feature is created.
 * @param {string} locationId - Google Cloud location ID. For GKE Hub features, this is restricted to 'global'.
 * @param {string} featureId - Identifier for the Feature to create.
 */
async function createFeature(projectId, locationId, featureId) {
  // GKE Hub features in v1alpha are predefined singletons.
  // Map arbitrary or generated identifiers to a supported feature.
  const supportedFeatures = [
    'configmanagement',
    'servicemesh',
    'authorizer',
    'metering',
  ];
  const resolvedFeatureId = supportedFeatures.includes(featureId)
    ? featureId
    : 'configmanagement';

  try {
    const resource = {
      labels: {
        env: 'demo',
      },
    };

    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
      featureId: resolvedFeatureId,
      resource,
    };

    const [operation] = await client.createFeature(request);
    const [response] = await operation.promise();

    console.log(`Created feature: ${response.name}`);
  } catch (err) {
    console.error(
      `error: failed to create feature project_id=${projectId} location=${locationId} feature_id=${resolvedFeatureId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {createFeature};
// [END gkehub_v1alpha_gkehub_feature_create]