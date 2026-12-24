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

// [START vmmigration_v1_vmmigration_targetproject_get]

const {VmMigrationClient} = require('@google-cloud/vmmigration');
const {status} = require('@grpc/grpc-js');

const client = new VmMigrationClient();

/**
 * Use the getTargetProject method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the target project resource. TargetProject is a global resource; only 'global' is supported.
 * @param {string} targetProjectId - The identifier of the target project resource to retrieve.
 */
async function getTargetProject(projectId, locationId, targetProjectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/targetProjects/${targetProjectId}`;

    const [targetProject] = await client.getTargetProject({name});

    console.log(`Retrieved target project: ${targetProject.name}`);
    console.log(`Target project destination: ${targetProject.project}`);
    return targetProject;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Failed to get target project ${targetProjectId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END vmmigration_v1_vmmigration_targetproject_get]

module.exports = { getTargetProject };