# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START retail_v2alpha_projectservice_loggingconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha
from google.protobuf import field_mask_pb2


def update_logging_config(project_id: str) -> None:
    """Updates the logging configuration for a project.

    Args:
        project_id: The Google Cloud project ID.
    """
    client = retail_v2alpha.ProjectServiceClient()

    logging_config = retail_v2alpha.LoggingConfig(
        name=f"projects/{project_id}/loggingConfig",
        default_log_generation_rule=retail_v2alpha.LoggingConfig.LogGenerationRule(
            logging_level=retail_v2alpha.LoggingConfig.LoggingLevel.LOG_ERRORS_AND_ABOVE
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["default_log_generation_rule"])

    try:
        response = client.update_logging_config(
            logging_config=logging_config,
            update_mask=update_mask,
        )
        print(f"Updated logging configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateLoggingConfig request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_projectservice_loggingconfig_update]