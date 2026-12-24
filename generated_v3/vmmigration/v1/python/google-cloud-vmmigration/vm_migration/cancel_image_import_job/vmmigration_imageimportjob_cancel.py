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

# [START vmmigration_v1_vmmigration_imageimportjob_cancel]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1


def cancel_image_import_job(
    project_id: str,
    location_id: str,
    image_import_id: str,
    image_import_job_id: str,
) -> None:
    """Cancels an active image import job.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region.
        image_import_id: The identifier of the parent image import resource.
        image_import_job_id: The identifier of the image import job to cancel.
    """
    client = vmmigration_v1.VmMigrationClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"imageImports/{image_import_id}/imageImportJobs/{image_import_job_id}"
    )

    request = vmmigration_v1.CancelImageImportJobRequest(name=name)

    try:
        operation = client.cancel_image_import_job(request=request)
        # The service returns ImageImportJob in the operation response rather than
        # CancelImageImportJobResponse. Set _result_type on the Operation future.
        operation._result_type = vmmigration_v1.ImageImportJob
        operation.result()
        print(f"Canceled image import job: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            "Error: Check that the resource is in a valid state to be canceled: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: CancelImageImportJob request failed for image import job "
            f"{image_import_job_id} under image import {image_import_id} in "
            f"project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )


# [END vmmigration_v1_vmmigration_imageimportjob_cancel]