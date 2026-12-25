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

// [START sqladmin_v1_sqlinstancesservice_demote_master]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Demotes a Cloud SQL primary instance to a read replica.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID of the primary instance to demote.
 * @param {string} masterInstanceId - The source representation instance ID acting as the external primary.
 */
async function demoteMaster(projectId, instanceId, masterInstanceId) {
  try {
    const body = {
      demoteMasterContext: {
        verifyGtidConsistency: {value: true},
        masterInstanceName: masterInstanceId,
        skipReplicationSetup: true,
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    // Initiate the demotion of the primary instance to a replica
    const [operation] = await client.demoteMaster(request);
    console.log(`Demote master operation started: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: demoteMaster failed (project=${projectId}, instance=${instanceId}): ${err.message || err}`
    );
    throw err;
  }
}

module.exports = {demoteMaster};
// [END sqladmin_v1_sqlinstancesservice_demote_master]