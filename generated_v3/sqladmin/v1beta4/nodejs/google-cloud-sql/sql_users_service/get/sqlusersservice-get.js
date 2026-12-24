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

// [START sqladmin_v1beta4_sqlusersservice_get]
'use strict';

const {SqlUsersServiceClient} = require('@google-cloud/sql');

const client = new SqlUsersServiceClient({fallback: true});

/**
 * Retrieve a database user from a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID, excluding the project ID.
 * @param {string} userId - The name of the database user in the Cloud SQL instance.
 */
async function get(projectId, instanceId, userId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
      name: userId,
    };

    const [user] = await client.get(request);
    console.log(`Database user retrieved: ${user.name}`);
    console.log(`Host: ${user.host}`);
  } catch (err) {
    console.error(
      `error: failed to get user '${userId}' in instance '${instanceId}' (project '${projectId}'): ${err.message}`
    );
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1beta4_sqlusersservice_get]