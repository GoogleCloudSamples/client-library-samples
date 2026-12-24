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

// [START sqladmin_v1beta4_sqlusersservice_list]
'use strict';

const {SqlUsersServiceClient} = require('@google-cloud/sql');

const client = new SqlUsersServiceClient({fallback: true});

/**
 * Lists database users for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (excluding the project ID).
 */
async function list(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.list(request);
    const users = Array.isArray(response) ? response : (response.items || []);

    if (users.length === 0) {
      console.log(`No users found for instance: ${instanceId}`);
      return;
    }

    for (const user of users) {
      console.log(`User: ${user.name}, Host: ${user.host || ''}`);
    }
  } catch (err) {
    console.error(`error: Failed to list users for project ${projectId}, instance ${instanceId}: ${err.message}`);
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1beta4_sqlusersservice_list]