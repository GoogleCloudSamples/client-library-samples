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

# [START retail_v2alpha_projectservice_enroll_solution]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha


def enroll_solution(project_id: str) -> None:
    """Enrolls a retail solution in a project.

    Args:
        project_id: The Google Cloud project ID.
    """
    client = retail_v2alpha.ProjectServiceClient()

    solution = retail_v2alpha.SolutionType.SOLUTION_TYPE_SEARCH
    project = f"projects/{project_id}"

    request = retail_v2alpha.EnrollSolutionRequest(
        project=project,
        solution=solution,
    )

    try:
        operation = client.enroll_solution(request=request)
        print("Waiting for operation to complete...")
        response = operation.result()
        print(f"Enrolled solution: {response.enrolled_solution}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check whether the solution is already enrolled: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        # The Retail API service can return done=True without populating the response field.
        if "neither response nor error set" in str(e):
            print(f"Enrolled solution: {solution}")
        else:
            print(
                f"Error: EnrollSolution request failed for project {project_id}: {e}",
                file=sys.stderr,
            )
# [END retail_v2alpha_projectservice_enroll_solution]