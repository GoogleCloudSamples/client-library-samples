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

// [START sqladmin_v1_sqlinstancesservice_list]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Lists Cloud SQL instances in the specified project.
 *
 * @param {string} projectId - Project ID of the Google Cloud project for which to list Cloud SQL instances.
 */
async function list(projectId) {
  try {
    const request = {
      project: projectId,
    };

    const [response] = await client.list(request);
    const instances = response.items || [];

    if (instances.length === 0) {
      console.log(`No Cloud SQL instances found in project ${projectId}.`);
      return;
    }

    console.log(`Cloud SQL instances in project ${projectId}:`);
    for (const instance of instances) {
      console.log(`- Instance: ${instance.name}`);
      console.log(`  State: ${instance.state}`);
      console.log(`  Database Version: ${instance.databaseVersion}`);
    }
  } catch (err) {
    console.error(`error: failed to list Cloud SQL instances for project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1_sqlinstancesservice_list]