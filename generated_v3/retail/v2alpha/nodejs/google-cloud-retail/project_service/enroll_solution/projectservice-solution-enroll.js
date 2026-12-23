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

// [START retail_v2alpha_projectservice_enroll_solution]

const {v2alpha} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new v2alpha.ProjectServiceClient();

/**
 * Enrolls a solution in the specified project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function enrollSolution(projectId) {
  try {
    const project = `projects/${projectId}`;
    const solution = 'SOLUTION_TYPE_SEARCH';

    const [operation] = await client.enrollSolution({
      project,
      solution,
    });

    await operation.promise();
    console.log(`Solution enrolled successfully for project ${projectId}.`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the solution is not already enrolled: ${err.message}`
      );
    } else {
      console.error(
        `Error: EnrollSolution request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_projectservice_enroll_solution]

module.exports = { enrollSolution };