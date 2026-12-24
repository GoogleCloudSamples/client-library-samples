// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START dialogflow_v3beta1_sessions_submit_answer_feedback]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// submitAnswerFeedback demonstrates how to submit user feedback on an agent response.
func submitAnswerFeedback(ctx context.Context, w io.Writer, responseID string, projectID string, locationID string, agentID string, sessionID string) error {
	session := fmt.Sprintf("projects/%s/locations/%s/agents/%s/sessions/%s", projectID, locationID, agentID, sessionID)
	answerFeedback := &cxpb.AnswerFeedback{
		Rating: cxpb.AnswerFeedback_THUMBS_UP,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"rating"},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewSessionsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewSessionsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.SubmitAnswerFeedbackRequest{
		Session:        session,
		ResponseId:     responseID,
		AnswerFeedback: answerFeedback,
		UpdateMask:     updateMask,
	}

	resp, err := client.SubmitAnswerFeedback(ctx, req)
	if err != nil {
		return fmt.Errorf("SubmitAnswerFeedback failed: %w", err)
	}

	fmt.Fprintf(w, "Submitted answer feedback with rating: %v\n", resp.GetRating())
	return nil
}

// [END dialogflow_v3beta1_sessions_submit_answer_feedback]