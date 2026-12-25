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

// [START parametermanager_v1_parametermanager_parameterversion_create]

const {ParameterManagerClient} = require('@google-cloud/parametermanager');
const {status} = require('@grpc/grpc-js');

const client = new ParameterManagerClient();

/**
 * Use the createParameterVersion method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 * @param {string} parameterId - The caller-chosen or server-assigned ID of the parent Parameter resource.
 * @param {string} parameterVersionId - The caller-chosen ID of the ParameterVersion to create (for example, 'v1').
 */
async function createParameterVersion(projectId, locationId, parameterId, parameterVersionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/parameters/${parameterId}`;
    const parameterVersion = {
      payload: {
        data: Buffer.from('example-parameter-value', 'utf8'),
      },
    };

    const [response] = await client.createParameterVersion({
      parent,
      parameterVersionId,
      parameterVersion,
    });

    console.log(`Created parameter version: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the parameter version ID is unique within the parameter: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the parent parameter exists and the project and location IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateParameterVersion request failed for parameter ${parameterId} and version ${parameterVersionId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END parametermanager_v1_parametermanager_parameterversion_create]

module.exports = { createParameterVersion };