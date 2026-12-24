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

// [START datafusion_v1beta1_datafusion_namespaces_list]

const {v1beta1} = require('@google-cloud/data-fusion');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.DataFusionClient();

/**
 * Lists namespaces in a Cloud Data Fusion instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance is located.
 * @param {string} instanceId - The identifier of the Data Fusion instance.
 */
async function listNamespaces(projectId, locationId, instanceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const request = {
      parent,
    };

    const [namespaces] = await client.listNamespaces(request);
    for (const namespace of namespaces) {
      console.log(`Namespace: ${namespace.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListNamespaces request failed for instance ${instanceId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END datafusion_v1beta1_datafusion_namespaces_list]

module.exports = {listNamespaces};