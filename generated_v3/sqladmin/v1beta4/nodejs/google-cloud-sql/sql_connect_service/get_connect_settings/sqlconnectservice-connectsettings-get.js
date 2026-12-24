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

// [START sqladmin_v1beta4_sqlconnectservice_connectsettings_get]
'use strict';

const {SqlConnectServiceClient} = require('@google-cloud/sql').v1beta4;

const client = new SqlConnectServiceClient({fallback: true});

/**
 * Retrieves connect settings for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. Does not include the project ID.
 */
async function getConnectSettings(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.getConnectSettings(request);

    console.log(`Retrieved connect settings for: ${instanceId}`);
    console.log(`Database version: ${response.databaseVersion}`);
    console.log(`Region: ${response.region}`);
  } catch (err) {
    console.error(
      `error: getConnectSettings failed for project=${projectId} instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getConnectSettings };
// [END sqladmin_v1beta4_sqlconnectservice_connectsettings_get]