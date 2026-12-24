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

// [START sqladmin_v1beta4_sqlinstancesservice_demote_master]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Demotes a standalone Cloud SQL instance to a read replica for an external server.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID of the standalone instance to demote.
 * @param {string} masterInstanceId - The source representation instance ID for the external primary.
 */
async function demoteMaster(projectId, instanceId, masterInstanceId) {
  const body = {
    demoteMasterContext: {
      kind: 'sql#demoteMasterContext',
      masterInstanceName: masterInstanceId,
      skipReplicationSetup: true,
    },
  };

  const request = {
    project: projectId,
    instance: instanceId,
    body,
  };

  try {
    const [operation] = await client.demoteMaster(request);
    console.log(`Operation Name: ${operation.name}`);
    console.log(`Operation Status: ${operation.status}`);
    console.log(`Operation Type: ${operation.operationType}`);
    console.log(`Target ID: ${operation.targetId}`);
  } catch (err) {
    console.error(`error: failed to demote master instance ${instanceId} in project ${projectId}: ${err.message}`);
    throw err;
  }
}

module.exports = {demoteMaster};
// [END sqladmin_v1beta4_sqlinstancesservice_demote_master]