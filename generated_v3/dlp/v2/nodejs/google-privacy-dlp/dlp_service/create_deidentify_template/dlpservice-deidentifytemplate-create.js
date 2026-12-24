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

// [START dlp_v2_dlpservice_deidentifytemplate_create]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Use the createDeidentifyTemplate method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} deidentifyTemplateId - The caller-chosen ID for the de-identify template (for example, 'sample-deidentify-template'). Can contain uppercase and lowercase letters, numbers, and hyphens, up to 100 characters. Can be empty to allow the system to generate one.
 */
async function createDeidentifyTemplate(projectId, deidentifyTemplateId) {
  try {
    // Configure masking configuration for sensitive phone numbers
    const characterMaskConfig = {
      maskingCharacter: '*',
    };

    const primitiveTransformation = {
      characterMaskConfig,
    };

    const infoTypeTransformations = {
      transformations: [
        {
          infoTypes: [{name: 'PHONE_NUMBER'}],
          primitiveTransformation,
        },
      ],
    };

    const deidentifyTemplate = {
      displayName: 'Sample De-identify Template',
      description: 'De-identify template for masking sensitive data',
      deidentifyConfig: {
        infoTypeTransformations,
      },
    };

    const parent = `projects/${projectId}`;

    const request = {
      parent,
      deidentifyTemplate,
      templateId: deidentifyTemplateId,
    };

    const [response] = await client.createDeidentifyTemplate(request);
    console.log(`Created de-identify template: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the template ID is unique: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: CreateDeidentifyTemplate failed for template ${deidentifyTemplateId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END dlp_v2_dlpservice_deidentifytemplate_create]

module.exports = { createDeidentifyTemplate };