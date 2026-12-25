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

// [START sqladmin_v1beta4_sqlinstancesservice_list]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Lists Cloud SQL instances in the specified project.
 *
 * @param {string} projectId - The Google Cloud project ID for which to list Cloud SQL instances.
 */
async function list(projectId) {
  try {
    const request = {
      project: projectId,
    };

    // Retrieve the list of Cloud SQL instances for the project.
    const [response] = await client.list(request);
    const instances = Array.isArray(response) ? response : response?.items || [];

    if (instances.length === 0) {
      console.log(`No Cloud SQL instances found in project ${projectId}.`);
      return;
    }

    for (const instance of instances) {
      console.log(`Instance: ${instance.name}`);
      console.log(`  Database Version: ${instance.databaseVersion}`);
      console.log(`  State: ${instance.state}`);
      console.log(`  Region: ${instance.region}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: project not found (${projectId}): ${err.message || err}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project (${projectId}): ${err.message || err}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid request parameter for project (${projectId}): ${err.message || err}`);
    } else {
      console.error(`error: failed to list Cloud SQL instances for project ${projectId}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1beta4_sqlinstancesservice_list]