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

// [START sqladmin_v1_sqlinstancesservice_get]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Retrieves metadata for a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} instanceId - The Cloud SQL instance ID (for example, 'example-instance-id').
 */
async function get(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [instance] = await client.get(request);

    console.log(`Instance: ${instance.name}`);
    console.log(`Database Version: ${instance.databaseVersion}`);
    console.log(`State: ${instance.state}`);
    console.log(`Region: ${instance.region}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: instance not found (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: failed to get Cloud SQL instance (projectId=${projectId}, instanceId=${instanceId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1_sqlinstancesservice_get]