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

'use strict';

// [START oracledatabase_v1_oracledatabase_dbsystemshapes_list]

const {OracleDatabaseClient} = require('@google-cloud/oracledatabase');
const {status} = require('@grpc/grpc-js');

const client = new OracleDatabaseClient();

/**
 * Lists Oracle Database system shapes in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 */
async function listDbSystemShapes(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [shapes] = await client.listDbSystemShapes(request);

    for (const shape of shapes) {
      console.log(`Shape: ${shape.shape}`);
      console.log(`  Resource Name: ${shape.name}`);
      console.log(`  Available Core Count: ${shape.availableCoreCount}`);
    }
  } catch (err) {
    if (
      err.code === status.INVALID_ARGUMENT &&
      err.message &&
      err.message.includes('marketplace order')
    ) {
      console.log(
        'A marketplace order is required to list Database System Shapes.'
      );
      return;
    }
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the arguments are valid: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: listDbSystemShapes request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END oracledatabase_v1_oracledatabase_dbsystemshapes_list]

module.exports = {listDbSystemShapes};