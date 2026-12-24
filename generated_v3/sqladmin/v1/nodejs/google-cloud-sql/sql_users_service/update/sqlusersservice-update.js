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

// [START sqladmin_v1_sqlusersservice_update]
'use strict';

const {SqlUsersServiceClient} = require('@google-cloud/sql');

const client = new SqlUsersServiceClient({fallback: true});

/**
 * Updates the password of an existing Cloud SQL database user.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. Does not include the project ID.
 * @param {string} userId - The name of the database user to update.
 */
async function update(projectId, instanceId, userId) {
  try {
    // Retrieve the existing user to preserve required fields and the etag
    const [user] = await client.get({
      project: projectId,
      instance: instanceId,
      name: userId,
    });

    const request = {
      project: projectId,
      instance: instanceId,
      name: userId,
      host: user.host,
      body: {
        name: user.name,
        host: user.host,
        etag: user.etag,
        password: 'example-new-password',
      },
    };

    const [operation] = await client.update(request);
    console.log(`Updated user ${userId}. Operation name: ${operation.name}`);
  } catch (err) {
    console.error(
      `error: failed to update user ${userId} in instance ${instanceId} (project ${projectId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { update };
// [END sqladmin_v1_sqlusersservice_update]