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

// [START sqladmin_v1beta4_sqlinstancesservice_get]
'use strict';

const {v1beta4} = require('@google-cloud/sql');
const {SqlInstancesServiceClient} = v1beta4;

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Retrieves information about a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID.
 */
async function get(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [instance] = await client.get(request);

    console.log(`Database Version: ${instance.databaseVersion}`);
    console.log(`Instance: ${instance.name}`);
    console.log(`State: ${instance.state}`);
  } catch (err) {
    console.error(`error: failed to retrieve Cloud SQL instance ${instanceId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { get };
// [END sqladmin_v1beta4_sqlinstancesservice_get]