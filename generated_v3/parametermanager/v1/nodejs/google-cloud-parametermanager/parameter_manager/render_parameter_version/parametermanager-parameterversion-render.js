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

// [START parametermanager_v1_parametermanager_render_parameter_version]

const {ParameterManagerClient} = require('@google-cloud/parametermanager');
const {status} = require('@grpc/grpc-js');

const client = new ParameterManagerClient();

/**
 * Use the renderParameterVersion method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region.
 * @param {string} parameterId - The caller-specified ID of the parameter.
 * @param {string} parameterVersionId - The ID or version number of the parameter version.
 */
async function renderParameterVersion(projectId, locationId, parameterId, parameterVersionId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/parameters/${parameterId}/versions/${parameterVersionId}`;

    const request = {
      name,
    };

    const [response] = await client.renderParameterVersion(request);

    console.log(`Rendered parameter version: ${response.parameterVersion}`);
    if (response.payload && response.payload.data) {
      console.log(`Payload data: ${response.payload.data.toString()}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parameter version exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: RenderParameterVersion request failed for parameter version ${parameterVersionId} of parameter ${parameterId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END parametermanager_v1_parametermanager_render_parameter_version]

module.exports = { renderParameterVersion };