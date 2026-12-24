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

// [START retail_v2alpha_projectservice_enrolledsolutions_list]

const {v2alpha} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new v2alpha.ProjectServiceClient();

/**
 * Lists enrolled solutions for a project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listEnrolledSolutions(projectId) {
  try {
    const parent = `projects/${projectId}`;
    const request = {
      parent,
    };

    const [response] = await client.listEnrolledSolutions(request);
    console.log(`Enrolled solutions for project ${projectId}:`);
    if (response.solutions && response.solutions.length > 0) {
      for (const solution of response.solutions) {
        console.log(`- ${solution}`);
      }
    } else {
      console.log('No enrolled solutions found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListEnrolledSolutions request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_projectservice_enrolledsolutions_list]

module.exports = { listEnrolledSolutions };