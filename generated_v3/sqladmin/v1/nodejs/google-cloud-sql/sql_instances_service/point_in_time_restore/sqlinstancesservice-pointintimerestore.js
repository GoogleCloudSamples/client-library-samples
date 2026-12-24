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

// [START sqladmin_v1_sqlinstancesservice_point_in_time_restore]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Restores a Cloud SQL instance to a specified point in time from a Backup and DR datasource.
 *
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id').
 * @param {string} datasource - Backup and DR datasource URI.
 * @param {string} pointInTime - Target recovery timestamp in RFC 3339 format.
 * @param {string} targetInstance - Name for the restored Cloud SQL instance.
 */
async function pointInTimeRestore(
  projectId,
  datasource,
  pointInTime,
  targetInstance
) {
  try {
    const timestampMs = Date.parse(pointInTime);
    const context = {
      datasource,
      pointInTime: {
        seconds: Math.floor(timestampMs / 1000),
        nanos: (timestampMs % 1000) * 1e6,
      },
      targetInstance,
    };
    const parent = `projects/${projectId}`;

    const request = {
      parent,
      context,
    };

    const [operation] = await client.pointInTimeRestore(request);
    console.log(`Operation Name: ${operation.name}`);
    if (operation.operationType) {
      console.log(`Operation Type: ${operation.operationType}`);
    }
    if (operation.status) {
      console.log(`Status: ${operation.status}`);
    }
    if (operation.targetId) {
      console.log(`Target Instance: ${operation.targetId}`);
    }
  } catch (err) {
    console.error(
      `error: pointInTimeRestore failed for project=${projectId}, datasource=${datasource}, targetInstance=${targetInstance}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {pointInTimeRestore};
// [END sqladmin_v1_sqlinstancesservice_point_in_time_restore]
