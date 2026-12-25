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

// [START ces_v1_agentservice_export_app]
'use strict';

const {AgentServiceClient} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new AgentServiceClient();

/**
 * Exports a Customer Engagement Suite app in JSON format.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} appId - The resource ID of the existing app to export.
 */
async function exportApp(projectId, locationId, appId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const exportFormat = 'JSON';

    const request = {
      name,
      exportFormat,
    };

    // Initiate the export operation and await completion.
    const [operation] = await client.exportApp(request);
    const [response] = await operation.promise();

    console.log('App export completed successfully.');
    console.log(`App ID: ${appId}`);
    if (response && response.appContent) {
      console.log(`Exported Content Size: ${response.appContent.length} bytes`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: app not found (projectId=${projectId}, locationId=${locationId}, appId=${appId}): ${err.details || err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied exporting app (projectId=${projectId}, locationId=${locationId}, appId=${appId}): ${err.details || err.message}`);
    } else if (err.code) {
      console.error(`error: Google API error code ${err.code} exporting app (projectId=${projectId}, locationId=${locationId}, appId=${appId}): ${err.details || err.message}`);
    } else {
      console.error(`error: failed to export app (projectId=${projectId}, locationId=${locationId}, appId=${appId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportApp };
// [END ces_v1_agentservice_export_app]