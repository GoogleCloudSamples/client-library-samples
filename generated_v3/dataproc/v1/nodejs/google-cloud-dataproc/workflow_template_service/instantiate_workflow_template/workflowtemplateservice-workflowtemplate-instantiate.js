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

// [START dataproc_v1_workflowtemplateservice_instantiate_workflow_template]
'use strict';

const {WorkflowTemplateServiceClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Instantiates a Dataproc workflow template and waits for completion.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location or region where the workflow template is defined (for example, 'us-central1').
 * @param {string} workflowTemplateId - The ID of the workflow template to instantiate.
 */
async function instantiateWorkflowTemplate(projectId, locationId, workflowTemplateId) {
  const client = locationId === 'global'
    ? new WorkflowTemplateServiceClient()
    : new WorkflowTemplateServiceClient({apiEndpoint: `${locationId}-dataproc.googleapis.com`});
  const name = `projects/${projectId}/locations/${locationId}/workflowTemplates/${workflowTemplateId}`;

  try {
    // Initiates the workflow template instantiation long-running operation
    const [operation] = await client.instantiateWorkflowTemplate({
      name,
    });

    // Waits for the execution operation to reach completion
    await operation.promise();

    console.log(`Workflow template instantiated successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Workflow template not found (project=${projectId}, location=${locationId}, workflowTemplateId=${workflowTemplateId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument (project=${projectId}, location=${locationId}, workflowTemplateId=${workflowTemplateId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, workflowTemplateId=${workflowTemplateId}): ${err.message}`);
    } else {
      console.error(`error: Failed to instantiate workflow template (project=${projectId}, location=${locationId}, workflowTemplateId=${workflowTemplateId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { instantiateWorkflowTemplate };
// [END dataproc_v1_workflowtemplateservice_instantiate_workflow_template]